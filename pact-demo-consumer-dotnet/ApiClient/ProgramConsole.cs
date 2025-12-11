using System;
using System.Net.Http;
using System.Threading.Tasks;
using Microsoft.Extensions.DependencyInjection;
using Microsoft.Extensions.Hosting;
using ApiClient.Api;

namespace ApiClientConsole
{
    class Program
    {
        static async Task Main(string[] args)
        {
            try
            {
                // Create host with dependency injection
                var builder = Host.CreateDefaultBuilder(args)
                    .ConfigureServices((context, services) =>
                    {
                        // Register the API with Dependency Injection
                        ApiClient.Extensions.IServiceCollectionExtensions.AddApi(services);
                    });

                using var host = builder.Build();
                var apiFactory = host.Services.GetRequiredService<ApiClient.Client.IApiFactory>();
                var b2bApi = apiFactory.Create<IB2bApi>();

                Console.WriteLine("Fetching all products from http://localhost:8080\n");
                var response = await b2bApi.GetAllProductsAsync();
                
                if (response.IsOk)
                {
                    var products = response.Ok();
                    if (products != null)
                    {
                        Console.WriteLine($"Found {products.Count} products:\n");
                        foreach (var product in products)
                        {
                            Console.WriteLine($"  ID: {product.Id}");
                            Console.WriteLine($"  Name: {product.Name}");
                            Console.WriteLine($"  Price: ${product.Price}");
                            Console.WriteLine($"  Description: {product.Description}");
                            Console.WriteLine();
                        }
                    }
                }
                else
                {
                    Console.WriteLine($"Error fetching products. Status code: {response.StatusCode}");
                }
            }
            catch (HttpRequestException ex)
            {
                Console.WriteLine($"HTTP Error: {ex.Message}");
                Console.WriteLine("Make sure the API server is running on http://localhost:8080");
            }
            catch (Exception ex)
            {
                Console.WriteLine($"An error occurred: {ex.Message}");
                Console.WriteLine($"Stack trace: {ex.StackTrace}");
            }
        }
    }
}
